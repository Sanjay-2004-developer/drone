package sg.bigo.ads.api;

import android.view.ViewGroup;

/* loaded from: classes4.dex */
public interface SplashAd extends InterfaceC8983Ad {
    public static final String APP_LOGO_TRANSITION_NAME = "bigoads:splash:app_logo";
    public static final String APP_NAME_TRANSITION_NAME = "bigoads:splash:app_name";

    public enum Style {
        VERTICAL_FULLSCREEN,
        VERTICAL_HALFSCREEN,
        HORIZONTAL
    }

    Style getStyle();

    boolean isSkippable();

    @Override // sg.bigo.ads.api.InterfaceC8983Ad
    @Deprecated
    void setAdInteractionListener(AdInteractionListener adInteractionListener);

    void setAdInteractionListener(SplashAdInteractionListener splashAdInteractionListener);

    void show();

    void showInAdContainer(ViewGroup viewGroup);
}
