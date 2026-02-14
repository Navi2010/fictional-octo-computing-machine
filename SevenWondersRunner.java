public class SevenWondersRunner {
    public static void main(String[] args){
        SevenWonders SW = new SevenWonders();

        SevenWonders GWC = new GreatWall();
        SevenWonders P = new Petra();
        SevenWonders C = new Colosseum();
        SevenWonders CI = new ChichenItza();
        SevenWonders MP = new MacchuPicchu();
        SevenWonders TM = new TajMahal();
        SevenWonders CR = new ChristTheRedeemer();

        SW.name();
        GWC.name();
        P.name();
        C.name();
        CI.name();
        MP.name();
        TM.name();
        CR.name();

        System.out.println();

        SW.location();
        GWC.location();
        P.location();
        C.location();
        CI.location();
        MP.location();
        TM.location();
        CR.location();

    }
}
