import java.util.*;

class UserDetails{
    int userId;
    String userName;
    UserDetails(int id, String name){
        this.userId=id;
        this.userName=name;
    }
}
class Post{
    int postId;
    int userId;
    String contentMessage;
    Post(int pid,int uid,String message){
        this.postId=pid;
        this.userId=uid;
        this.contentMessage=message;
    }
}
class Story{
    int storyId;
    int userId;
    String storyContent;
    String postDate;
    String postTime;
    Story(int pid,int uid,String message,String date,String time){
        this.storyId=pid;
        this.userId=uid;
        this.storyContent=message;
        this.postDate=date;
        this.postTime=time;
    }
}
class SocialMediaSystem{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<UserDetails> users=new ArrayList<>();
        users.add(new UserDetails(100,"Arun"));
        ArrayList<Post> posts=new ArrayList<>();
        ArrayList<Story> stories=new ArrayList<>();
        HashMap<Integer,ArrayList<Integer>> likeMap=new HashMap<>();
        System.out.println("Welcome to Mr. Cooper Social Media Platform");
        System.out.println("1.\tSignUp\n2.\tLogin\n3.\tCreate Post\n4.\tCreate Stories\n5.\tView Posts\t\n6.\tView Stories\n7.\tLike the post\n8.\t\tExit");
        while(true){
            System.out.println("Enter your choice:");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                System.out.println("Signup option is not yet build");
                break;
                case 2:
                int flag=0;
                System.out.println("Enter your userID for login:");
                int userId1=sc.nextInt();
                for(UserDetails i:users){
                    if(i.userId==userId1){
                        System.out.println("You are Logged in Successfully!");
                        flag=1;
                        break;
                    }
                }
                if(flag==0){
                    System.out.println("No userId is found in the DB");
                }
                break;
                case 3:
                System.out.println("You are Looking to create a post.");
                posts.add(new Post(1000,100,"Happy to Share my Mr. Coopers Interview Journey"));
                posts.add(new Post(1001,100,"Sairam College Admission are opened"));
                System.out.println("Two Static posts are Created");
                break;
                case 4:
                System.out.println("You are Looking to create your very first Stories in our social Media");
                System.out.println("Enter the storyId:");
                int storyId=sc.nextInt();
                System.out.println("Enter the userId:");
                int userId=sc.nextInt();
                System.out.print("Enter the storyContent:");
                String story=sc.next();
                String pdate="06-05-2025";
                String ptime="12:00";
                stories.add(new Story(storyId, userId, story,pdate,ptime));
                System.out.println("Story is Successfully Created");
                break;
                case 5:
                System.out.println("You are Looking to view the post of other users. Great");
                System.out.println("Here you go");
                for(Post i:posts){
                    System.out.printf("userID - %d\t\tPostContent - %s\n",i.userId,i.contentMessage);
                }
                break;
                case 6:
                System.out.println("You are Looking to view the Stories of the other Users. Great");
                System.out.println("Here go");
                for(Story i:stories){
                    System.out.printf("userId - %d\t\tStoryId - %d\t\tStoryContent - %s\t\tPostTime - %s\n",i.userId,i.storyId,i.storyContent,i.postTime);
                }
                break;
                case 7:
                System.out.println("You are Looking to give Like to the post");
                System.out.println("Enter the PostId you need to :");
                int postId=sc.nextInt();
                int user=100;
                if(!(likeMap.containsKey(postId))){
                    likeMap.put(postId,new ArrayList<>());
                    likeMap.get(postId).add(user);
                    likeMap.get(postId).add(1);
                }else{
                    likeMap.get(postId).add(likeMap.get(postId).get(1)+1);
                }
                break;
                case 8:
                System.out.println("Thanks for Visiting our platform");
                System.exit(0);
                default:
                System.out.print("Please Enter the Valid Choice");

            }
        }
    }
}