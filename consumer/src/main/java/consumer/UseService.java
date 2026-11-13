package consumer;

import service.DoSomething;
import service.impl.DoSomethingImpl;

import java.sql.Connection;

public class UseService {
    static void main() {
        System.out.println("using service from another module");
        DoSomething doSomething = new DoSomethingImpl();
        doSomething.foo();

        Module provider = DoSomethingImpl.class.getModule();
        Module consumer = UseService.class.getModule();
        Module sqlModule = Connection.class.getModule();
        boolean canRead = consumer.canRead(provider);
        boolean canUse = consumer.canUse(DoSomethingImpl.class);

        System.out.println("Consumer can read module  provider ?"+ canRead);
        System.out.println("Consumer can use code fron  provider ?"+ canUse);
        System.out.println("Consumer can use java.sql.Connection ?"+ consumer.canUse(Connection.class));
    }
}
