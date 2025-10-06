package sg.bigo.ads.core.h;

import android.content.Context;
import android.util.Log;
import android.webkit.WebView;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import sg.bigo.ads.common.utils.u;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes4.dex */
public class e extends WebView {

    /* renamed from: e, reason: collision with root package name */
    protected boolean f19713e;

    e(Context context) {
        super(context);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setMixedContentMode(0);
    }

    public static e a(Context context) {
        try {
            return new e(context);
        } catch (Exception e2) {
            sg.bigo.ads.core.d.a.a(PathInterpolatorCompat.MAX_NUM_POINTS, IMediaPlayer.MEDIA_INFO_MEDIA_ACCURATE_SEEK_COMPLETE, Log.getStackTraceString(e2));
            return null;
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.f19713e) {
            return;
        }
        this.f19713e = true;
        stopLoading();
        u.a(this);
        removeAllViews();
        setWebChromeClient(null);
        setWebViewClient(null);
        super.destroy();
    }
}
