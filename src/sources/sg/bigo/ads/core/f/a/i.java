package sg.bigo.ads.core.f.a;

import org.w3c.dom.Node;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    final Node f19651a;

    public i(Node node) {
        this.f19651a = node;
    }

    public final String a() {
        return sg.bigo.ads.core.f.a.e(this.f19651a, "type");
    }

    public final String b() {
        return sg.bigo.ads.core.f.a.b(this.f19651a);
    }

    public final int c() {
        return sg.bigo.ads.core.f.a.d(this.f19651a, "fileSize").intValue();
    }

    public final int d() {
        return sg.bigo.ads.core.f.a.d(this.f19651a, IjkMediaMeta.IJKM_KEY_BITRATE).intValue();
    }

    public final String e() {
        return sg.bigo.ads.core.f.a.e(this.f19651a, "md5");
    }
}
