package keywordInJava;

class FinalKeyword {
    public static void main(String[] args) {
        final int age = 25;
//        age = 30; // Compilation error
        System.out.println(age); // 25

    }
}