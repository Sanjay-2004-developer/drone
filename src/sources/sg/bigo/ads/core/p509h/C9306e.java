package sg.bigo.ads.core.p509h;

import android.content.Context;
import android.util.Log;
import android.webkit.WebView;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import sg.bigo.ads.common.utils.C9136u;
import sg.bigo.ads.core.p498d.C9252a;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: sg.bigo.ads.core.h.e */
/* loaded from: classes4.dex */
public class C9306e extends WebView {

    /* renamed from: e */
    protected boolean f27589e;

    C9306e(Context context) {
        super(context);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setMixedContentMode(0);
    }

    /* renamed from: a */
    public static C9306e m31353a(Context context) {
        try {
            return new C9306e(context);
        } catch (Exception e2) {
            C9252a.m31116a(PathInterpolatorCompat.MAX_NUM_POINTS, IMediaPlayer.MEDIA_INFO_MEDIA_ACCURATE_SEEK_COMPLETE, Log.getStackTraceString(e2));
            return null;
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.f27589e) {
            return;
        }
        this.f27589e = true;
        stopLoading();
        C9136u.m30809a(this);
        removeAllViews();
        setWebChromeClient(null);
        setWebViewClient(null);
        super.destroy();
    }
}
