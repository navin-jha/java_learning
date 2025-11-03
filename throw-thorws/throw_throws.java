// package throw-thorws;

public class throw_throws {
    public static int greed() {
       try {
            int a = 50;
            int b = 0;
            int c = a/b;
            return c;

        } catch (Exception e) {
            System.out.println(e);
            
        // } finally {
            System.out.println("this is cleanep resource.. and the last of bthe progrsms!  " );
        }

        return 0;
    }

    public static void main(String[] args) {
        int k=greed();
        System.out.println(k);

    }
}
