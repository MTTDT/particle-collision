package edu.ktu.ds.lab3.demo;
import edu.ktu.ds.lab3.utils.Circle;
import edu.ktu.ds.lab3.utils.Vector;
import edu.ktu.ds.lab3.utils.CollisionEvent;
import edu.ktu.ds.lab3.utils.MyPriorityQueue;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.BenchmarkParams;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.*;
import java.util.concurrent.TimeUnit;
@BenchmarkMode(Mode.AverageTime)
@State(Scope.Benchmark)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@Warmup(time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(time = 1, timeUnit = TimeUnit.SECONDS)
public class Benchmark {
    @State(Scope.Benchmark)
    public static class FullQueues {
        MyPriorityQueue<CollisionEvent> queue;
        PriorityQueue<CollisionEvent> builtInPriorityQueue;

        Circle[] circles;


        @Setup(Level.Iteration)
        public void generateElements(BenchmarkParams params) {
          circles = Benchmark.generateElements(Integer.parseInt(params.getParam("elementCount")));
            queue = new MyPriorityQueue<>();
            builtInPriorityQueue = new PriorityQueue<>();
        }
//        @Setup(Level.Invocation)
//        public void fillQeues(BenchmarkParams params) {
////           addElements(circles, builtInPriorityQueue, queue);
//        }
    }
    @Param({"100"})
    public int elementCount;
    Circle[] circles;
    int count;
    @Setup(Level.Iteration)
    public void generateElements() {
        circles = generateElements(elementCount);
    }
    static Circle[] generateElements(int count) {
        return new CirclesGenerator().generateShuffle(count, 1.0);
    }

    @org.openjdk.jmh.annotations.Benchmark
    public void addInMyQueue(FullQueues fq, Blackhole bh){
       bh.consume(addElementsInMyQueue(fq.circles, fq.queue));
    }
    @org.openjdk.jmh.annotations.Benchmark
    public void addInPriorityQueue(FullQueues fq, Blackhole bh){
        bh.consume(addElementsInPriorityQueue(fq.circles, fq.builtInPriorityQueue));
    }


    public static MyPriorityQueue<CollisionEvent> addElementsInMyQueue(Circle[] circles, MyPriorityQueue<CollisionEvent> queue) {
        for(int i = 0; i < circles.length; i++){
            for(int j = i+1; j <  circles.length; j++){
                queue.offer(new CollisionEvent(0, 0, circles[i], circles[j]));
            }
            queue.offer(new CollisionEvent(0, 0, circles[i], null));
        }
        return queue;
    }
    public static PriorityQueue<CollisionEvent> addElementsInPriorityQueue(Circle[] circles, PriorityQueue<CollisionEvent> queue) {
        for(int i = 0; i < circles.length; i++){
            for(int j = i+1; j <  circles.length; j++){
                queue.offer(new CollisionEvent(0, 0, circles[i], circles[j]));
            }
            queue.offer(new CollisionEvent(0, 0, circles[i], null));
        }
        return queue;
    }

    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(Benchmark.class.getSimpleName())
                .forks(1)
                .build();
        new Runner(opt).run();
    }
}
