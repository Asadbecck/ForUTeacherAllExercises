package com.example.coroutineslab

import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    task1()
    task2()
    task3()
    task4()
    task5()
}

suspend fun task1() = coroutineScope {
    launch { delay(200); println("First finished") }
    launch { delay(100); println("Second finished") }
    println("Tasks started")
}

suspend fun task2() {
    suspend fun fetchUser(tryNum: Int) =
        delay(100).let { if (tryNum < 3) null else "Alice" }

    suspend fun loadWithRetry(limit: Int) {
        for (i in 1..limit) {
            fetchUser(i)?.let { println("Loaded: $it"); return }
            println("Attempt $i failed")
        }
        println("Offline: showing cached profile")
    }

    loadWithRetry(3)
    loadWithRetry(2)
}

suspend fun task3() = coroutineScope {
    val job = launch {
        try {
            repeat(5) { println("step $it"); delay(100) }
        } finally {
            println("resources cleaned")
        }
    }
    delay(250)
    job.cancelAndJoin()
    println("cancelled=${job.isCancelled}")
}

suspend fun task4() = coroutineScope {
    suspend fun getCity(): String { delay(100); return "Tashkent" }
    suspend fun getTemp(): Int { delay(100); return 24 }

    val seq = measureTimeMillis { getCity(); getTemp() }
    println("Sequential: ${seq}ms")

    val par = measureTimeMillis {
        val city = async { getCity() }
        val temp = async { getTemp() }
        println("${city.await()}: ${temp.await()}°C")
    }
    println("Parallel: ${par}ms")
}

suspend fun task5() = coroutineScope {
    launch(Dispatchers.Default) { println("Default: ${Thread.currentThread().name}") }
    launch(Dispatchers.IO) { println("IO: ${Thread.currentThread().name}") }
    launch(Dispatchers.Unconfined) { println("Unconfined: ${Thread.currentThread().name}") }

    newSingleThreadContext("WorkerThread").use { single ->
        launch(single) {
            println("Before delay: ${Thread.currentThread().name}")
            delay(50)
            println("After delay: ${Thread.currentThread().name}")
        }.join()
    }

    launch { println("Parent context: ${Thread.currentThread().name}") }
}
