class App {
    public static void main(String[] args) {
        System.out.println("🚀 Jenkins + Maven + Docker Pipeline Running!");
        
        for (int i = 1; i <= 5; i++) {
            System.out.println("Step " + i + " executed");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {}
        }

        System.out.println("✅ Build Successful!");
    }
}