package sg.bigo.ads.api;

/* loaded from: classes4.dex */
public interface VideoController {

    public interface VideoLifeCallback {
        void onMuteChange(boolean z);

        void onVideoEnd();

        void onVideoPause();

        void onVideoPlay();

        void onVideoStart();
    }

    /* renamed from: sg.bigo.ads.api.VideoController$a */
    public interface InterfaceC8987a extends VideoLifeCallback {
        /* renamed from: a */
        void mo29747a();

        /* renamed from: b */
        void mo29748b();
    }

    /* renamed from: sg.bigo.ads.api.VideoController$b */
    public interface InterfaceC8988b {
        /* renamed from: a */
        void mo29749a();

        /* renamed from: b */
        void mo29750b();
    }

    /* renamed from: sg.bigo.ads.api.VideoController$c */
    public interface InterfaceC8989c {
        /* renamed from: a */
        void mo29936a(int i2, int i3);
    }

    InterfaceC8988b getLoadHTMLCallback();

    InterfaceC8989c getProgressChangeListener();

    VideoLifeCallback getVideoLifeCallback();

    boolean isMuted();

    boolean isPaused();

    boolean isPlaying();

    void mute(boolean z);

    void notifyResourceReady();

    void pause();

    void play();

    void setLoadHTMLCallback(InterfaceC8988b interfaceC8988b);

    void setProgressChangeListener(InterfaceC8989c interfaceC8989c);

    void setVideoLifeCallback(VideoLifeCallback videoLifeCallback);
}
