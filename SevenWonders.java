public class SevenWonders {
    void name(){
        System.out.println("Names of the Seven Wonders of the world:");
    }

    void location(){
        System.out.println("Location of the seven wonders: ");
    }
}

class GreatWall extends SevenWonders{
    void name(){
        System.out.println("1. Great Wall of China");
    }
    void location(){
        System.out.println("The Great Wall of China is located in Northern China ");
    }
}

class Petra extends SevenWonders{
    void name(){
        System.out.println("2. Petra");
    }
    void location(){
        System.out.println("Petra is located in Ma'an, Jordan");
    }
}

class Colosseum extends SevenWonders{
    void name(){
        System.out.println("3. Colosseum");
    }
    void location(){
        System.out.println("Colosseum is located in Rome, Italy");
    }
}

class ChichenItza extends SevenWonders{
    void name(){
        System.out.println("4. Chichén Itzá");
    }
    void location(){
        System.out.println("The Chichén Itzá is located in Yucatán Peninsula, Mexico");
    }
}

class MacchuPicchu extends SevenWonders{
    void name(){
        System.out.println("5. Macchu Picchu");
    }
    void location(){
        System.out.println("Macchu Picchu is located in the Cusco Region, Peru");
    }
}

class TajMahal extends SevenWonders{
    void name(){
        System.out.println("6. Taj Mahal");
    }
    void location(){
        System.out.println("The Taj Mahal is located in Agra, India");
    }
}

class ChristTheRedeemer extends SevenWonders{
    void name(){
        System.out.println("7. Christ the Redeemer");
    }
    void location(){
        System.out.println("Christ the Redeemer is located in Rio de Janiero, Brazil.");
    }
}
