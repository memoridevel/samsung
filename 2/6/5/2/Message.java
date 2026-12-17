interface Message {
    void send();

    void delete(int i);

    String read(int i);

    int maxSize = 0;
}