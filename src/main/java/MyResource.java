
class MyResource implements AutoCloseable {

    @Override
    public void close() throws Exception {
        System.out.println("Resource closed");
    }
}
