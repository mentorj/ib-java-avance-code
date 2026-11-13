module consumer {
  requires provider;
  requires java.sql;
  uses service.DoSomething;
  uses service.impl.DoSomethingImpl;

}