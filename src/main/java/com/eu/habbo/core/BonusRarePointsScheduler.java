package com.eu.habbo.core;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class BonusRarePointsScheduler implements Runnable{
    private Logger LOGGER = LoggerFactory.getLogger(BonusRarePointsScheduler.class);
    private static BonusRarePointsScheduler BonusRarePointsThreadInstance;
    private ScheduledFuture Future;
    private boolean active = false;
    private static final int BONUS_POINT_DEFAULT = 1;
    private static final String KEY_LAST_REWARD_POINT = "key_bonus_rare_last_points";

    public BonusRarePointsScheduler(){}

    public void initialize() {
        this.Future = Emulator.getThreading().getService().scheduleAtFixedRate(this, 1, 1, TimeUnit.MINUTES);
        this.active = true;
    }

    public static BonusRarePointsScheduler getInstance() {
        if (BonusRarePointsThreadInstance == null)
            BonusRarePointsThreadInstance = new BonusRarePointsScheduler();

        return BonusRarePointsThreadInstance;
    }

    @Override
    public void run() {
        try{
            if(!active){
                return;
            }

            Habbo habbo;
            for (Map.Entry<Integer, Habbo> map : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
                habbo = map.getValue();
                try {
                    if (habbo != null) {

                        if(!habbo.getHabboStats().cache.containsKey(KEY_LAST_REWARD_POINT)){
                            habbo.getHabboStats().cache.put(KEY_LAST_REWARD_POINT, Emulator.getIntUnixTimestamp());
                            continue;
                        }

                        int lastRewardPoints = (int) habbo.getHabboStats().cache.get(KEY_LAST_REWARD_POINT);
                        int PLAYER_REWARD_INTERVAL = 60;
                        boolean needsReward = (Emulator.getIntUnixTimestamp() - lastRewardPoints) >= (60 * (PLAYER_REWARD_INTERVAL));

                        if(needsReward){
                            habbo.giveBonusPoints(BONUS_POINT_DEFAULT);
                            habbo.getHabboStats().cache.remove(KEY_LAST_REWARD_POINT);
                            habbo.getHabboStats().cache.put(KEY_LAST_REWARD_POINT, Emulator.getIntUnixTimestamp());
                        }
                    }
                } catch (Exception e) {
                    LOGGER.error("Caught exception", e);
                }
            }

        }catch (Exception e){
            LOGGER.error("Error during BonusRarePoints thread", e);
        }
    }

    public void stop() {
        active = false;
        Future.cancel(false);
    }
}
