public class Main {
    public static void main(String[] args) {
        User u = new User("alex", "alex@mail.com");
        Comment c = new Comment(u, "Hello!");

        FriendRequestStatus fr = FriendRequestStatus.ACCEPTED;
        MessageStatus ms = MessageStatus.DELIVERED;

        String result = switch (fr) {
            case PENDING -> "Request pending";
            case ACCEPTED -> "Friends now";
            case DECLINED -> "Declined";
            case CANCELED -> "Canceled";
        };

        System.out.println(u);
        System.out.println(c);
        System.out.println(result);
        System.out.println("Message status: " + ms);
    }
}
