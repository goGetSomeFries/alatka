package com.alatka.framework.tool.config;

public class PollerMetadataProperty {

    private long maxMessagesPerPoll;

    private TriggerProperty trigger;

    public static class TriggerProperty {

        private long initialDelay;
        private long period;
        private boolean fixedRate;

        public long getInitialDelay() {
            return initialDelay;
        }

        public void setInitialDelay(long initialDelay) {
            this.initialDelay = initialDelay;
        }

        public long getPeriod() {
            return period;
        }

        public void setPeriod(long period) {
            this.period = period;
        }

        public boolean isFixedRate() {
            return fixedRate;
        }

        public void setFixedRate(boolean fixedRate) {
            this.fixedRate = fixedRate;
        }
    }

    public long getMaxMessagesPerPoll() {
        return maxMessagesPerPoll;
    }

    public void setMaxMessagesPerPoll(long maxMessagesPerPoll) {
        this.maxMessagesPerPoll = maxMessagesPerPoll;
    }

    public TriggerProperty getTrigger() {
        return trigger;
    }

    public void setTrigger(TriggerProperty trigger) {
        this.trigger = trigger;
    }
}
