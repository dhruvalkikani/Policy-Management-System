public interface PolicyFeatures {
    default void printWelcomeMessage() {
        System.out.println("Welcome to HDFC Life Policy Management!");
    }

    static void companyInfo() {
        System.out.println("HDFC Life: Your trusted insurance partner.");
    }
}
