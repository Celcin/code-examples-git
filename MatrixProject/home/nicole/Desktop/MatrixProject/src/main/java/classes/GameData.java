package classes;

//------------------------------------------------------------------------------------

//CLASS NAME
public class GameData
{

//------------------------------------------------------------------------------------

    //MEMBER VARIABLES
    String PID;
    String MapName;
    int Highscore;
    int Time;
    String Date;

//------------------------------------------------------------------------------------

    //CONSTRUCTOR 1
    public GameData(String PID, String mapName, int highscore, int time, String date)
    {
        this.PID = PID;
        MapName = mapName;
        Highscore = highscore;
        Time = time;
        Date = date;
    }

//------------------------------------------------------------------------------------

    //CONSTRUCTOR 2
    public GameData(String mapName, int highscore, int time, String date)
    {
        MapName = mapName;
        Highscore = highscore;
        Time = time;
        Date = date;
    }
}