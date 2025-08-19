public class User{
    private String id ;
    private String name ;
    private String email ;
 
    User(String id , String name , String email){
        this.name = name ;
        this.id = id ;
        this.email = email;
    }

    public String getId(){ return id; }
    public String getName(){ return name;}
    public String getEmail(){ return email;}

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return (id.equals(user.id) &&
                email.equals(user.email) &&
                name.equals(user.name));
    }
    public int hashCode() {
    return id.hashCode();
    }

}






