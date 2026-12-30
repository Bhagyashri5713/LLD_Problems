package Meeting_Scheduler.obervers;

import Meeting_Scheduler.entities.Meeting;

public interface MeetingObserver {
    void onMeetingScheduled(Meeting meeting);
    void onMeetingCancelled(Meeting meeting);
}
