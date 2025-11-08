package com.avitech.app.commands;

import com.avitech.app.database.UserRepository;

import java.util.List;
import java.util.concurrent.CountDownLatch;

public class TestCommand implements Command {

    private final int id;
    private final List<Integer> executionOrder;
    private final CountDownLatch latch;

    TestCommand(int id, List<Integer> executionOrder, CountDownLatch latch) {
        this.id = id;
        this.executionOrder = executionOrder;
        this.latch = latch;
    }

    @Override
    public void execute(UserRepository repository) {
        executionOrder.add(id);
        latch.countDown();
    }
}
