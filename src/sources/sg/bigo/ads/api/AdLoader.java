package sg.bigo.ads.api;

/* loaded from: classes4.dex */
public interface AdLoader<T> {

    public interface Builder<T extends InterfaceC8983Ad, S extends Builder, U extends AdLoader> {
        U build();

        S withAdLoadListener(AdLoadListener<T> adLoadListener);

        S withExt(String str);
    }
}
