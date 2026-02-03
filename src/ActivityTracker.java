public class ActivityTracker {
    private int goal;
    private int sessions;
    private int maxMinutes;
    private int totalMinutes;

    public ActivityTracker(int n){
        goal = n;
        sessions = 0;
        maxMinutes = 0;
        totalMinutes = 0;
    }

    public int getMaxMinutes() {
        return maxMinutes;
    }

    public int getSessions() {
        return sessions;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public boolean goalAchieved(){
        return totalMinutes >= goal;
    }

    public void logMinutes(int m){
        totalMinutes += m;
        if (m > maxMinutes) maxMinutes = m;
        sessions ++;
    }
}
