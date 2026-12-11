/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Athletes;

/**
 *
 * @author speciosr
 */
public class FootballPlayerStats extends Athlete
{
    private int rushingYards;
    private int recievingYards;

    public FootballPlayerStats(int rushingYards, int recievingYards, int age) {
        super(age);
        this.rushingYards = rushingYards;
        this.recievingYards = recievingYards;
    }

    @Override
    public String toString() {
        return "FootballPlayerStats{" + "rushingYards=" + rushingYards + ", recievingYards=" + recievingYards + '}';
    }
    
    
}
