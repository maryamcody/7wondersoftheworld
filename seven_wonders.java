class wonder{
    void show(){
        System.out.println("7 wonders of the world");
    }
    void location(){
        System.out.println("Location of 7 wonders of the world");
    }


}
class tajmahal extends wonder{
    void show(){
        System.out.println("Taj Mahal");

    }
    void location(){
        System.out.println("India");
    }
}
class greatwall extends wonder{
    void show(){
        System.out.println("Great Wall of China");
    }
    void location(){
        System.out.println("China");
    }
}
class colosseum extends wonder{
    void show(){
        System.out.println("Colosseum");
    }
    void location(){
        System.out.println("Italy");
    }
}
class petra extends wonder{
    void show(){
        System.out.println("Petra");
    }
    void location(){
        System.out.println("Jordan");
    }
}
class machupicchu extends wonder{
    void show(){
        System.out.println("Machu Picchu");
    }
    void location(){
        System.out.println("Peru");
    }
}
class christtheredeemer extends wonder{
    void show(){
        System.out.println("Christ the Redeemer");
    }
    void location(){
        System.out.println("Brazil");
    }
}
class chichenitza extends wonder{
    void show(){
        System.out.println("Chichen Itza");
    }
    void location(){
        System.out.println("Mexico");
    }
}
class seven_wonders{
    public static void main(String args[]){
        wonder w = new wonder();
        w.show();
        w.location();
        tajmahal t = new tajmahal();
        t.show();
        t.location();
        greatwall g = new greatwall();
        g.show();
        g.location();
        colosseum c = new colosseum();
        c.show();
        c.location();
        petra p = new petra();
        p.show();
        p.location();
        machupicchu m = new machupicchu();
        m.show();
        m.location();
        christtheredeemer r = new christtheredeemer();
        r.show();
        r.location();
        chichenitza ch = new chichenitza();
        ch.show();
        ch.location();

    }
}