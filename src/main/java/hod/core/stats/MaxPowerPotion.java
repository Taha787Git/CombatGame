package hod.core.stats;

public class MaxPowerPotion extends StatsDecorator{

    public MaxPowerPotion(Stats decoratedStats) {
        super(decoratedStats);
    }

    @Override
    public int attack(){
        return 15;
    }

    @Override
    public int defense(){
        return 10;
    }
}
