public class FileManager {
    public boolean isNonEmpty(String s) {
        return s != null && !s.trim().isEmpty();
    }

    public static void main(String[] args) {
        FileManager fm = new FileManager();
        System.out.println("FileManager loaded. Test ok? " + fm.isNonEmpty("hello"));
    }
    
}
