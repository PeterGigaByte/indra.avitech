package com.avitech.app.commands;

import com.avitech.app.database.UserRepository;
import com.avitech.app.database.implementations.InMemoryUserRepository;
import com.avitech.app.processor.CommandProcessor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class CommandProcessorTest {

    @Test
    @DisplayName("CommandProcessor should process commands in FIFO order")
    void commandsAreProcessedInFifoOrder() throws InterruptedException {
        UserRepository repository = new InMemoryUserRepository();
        CommandProcessor processor = new CommandProcessor(repository);

        List<Integer> order = Collections.synchronizedList(new ArrayList<>());
        CountDownLatch latch = new CountDownLatch(3);

        Thread consumerThread = new Thread(processor, "test-consumer");
        consumerThread.start();

        processor.submit(new TestCommand(1, order, latch));
        processor.submit(new TestCommand(2, order, latch));
        processor.submit(new TestCommand(3, order, latch));

        boolean allExecuted = latch.await(2, TimeUnit.SECONDS);

        processor.shutdown();
        consumerThread.join(2_000);

        assertTrue(allExecuted, "All commands should have been executed within timeout");
        assertEquals(List.of(1, 2, 3), order, "Commands should be executed in FIFO order");
    }

    @Test
    @DisplayName("Submitting command after shutdown should throw IllegalStateException")
    void submitAfterShutdownShouldThrow() {
        UserRepository repository = new InMemoryUserRepository();
        CommandProcessor processor = new CommandProcessor(repository);

        processor.shutdown();

        List<Integer> order = new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(1);

        assertThrows(IllegalStateException.class,
                () -> processor.submit(new TestCommand(99, order, latch)),
                "Submitting command after shutdown must throw IllegalStateException");
    }
}
