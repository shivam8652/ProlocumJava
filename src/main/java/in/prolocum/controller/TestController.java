package in.prolocum.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/test")
@RestController
public class TestController {

    @GetMapping
    public String test(){

        Runtime runtime = Runtime.getRuntime();

        long totalMemory = runtime.totalMemory() / (1024 * 1024);
        long freeMemory = runtime.freeMemory() / (1024 * 1024);
        long maxMemory = runtime.maxMemory() / (1024 * 1024);
        long usedMemory = totalMemory - freeMemory;

        System.out.println("Used Heap: " + usedMemory + " MB");
        System.out.println("Allocated Heap: " + totalMemory + " MB");
        System.out.println("Maximum Heap: " + maxMemory + " MB");

        Thread thread = Thread.currentThread();

        return String.format("""
        Thread Name: %s
        Is Virtual: %s
        Thread ID: %d
        """,
                thread.getName(),
                thread.isVirtual(),
                thread.threadId()
        );
    }
}
