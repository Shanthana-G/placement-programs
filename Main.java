
class Permissions {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    // Grant permission
    static int grant(int current, int flag) {
        return current | flag;
    }

    // Revoke permission
    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    // Check permission
    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    // Toggle permission
    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    // Display permissions
    static String describe(int current) {
        String result = "";

        if (has(current, ENTER))
            result += "ENTER";

        if (has(current, LOCK))
            result += (result.isEmpty() ? "" : "|") + "LOCK";

        if (has(current, GUEST))
            result += (result.isEmpty() ? "" : "|") + "GUEST";

        if (has(current, FREEZE))
            result += (result.isEmpty() ? "" : "|") + "FREEZE";

        return result.isEmpty() ? "NONE" : result;
    }
}

class Main {
    public static void main(String[] args) {

        int permission = 0;

        permission = Permissions.grant(permission, Permissions.ENTER);
        permission = Permissions.grant(permission, Permissions.GUEST);
        System.out.println(Permissions.describe(permission));

        permission = Permissions.toggle(permission, Permissions.LOCK);
        System.out.println(Permissions.describe(permission));

        permission = Permissions.revoke(permission, Permissions.ENTER);
        System.out.println(Permissions.describe(permission));
    }
}
