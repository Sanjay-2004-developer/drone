package sg.bigo.ads.core.mraid;

import com.vungle.ads.internal.presenter.MRAIDPresenter;

/* renamed from: sg.bigo.ads.core.mraid.g */
/* loaded from: classes4.dex */
public enum EnumC9319g {
    CLOSE("close"),
    UNLOAD("unload"),
    EXPAND { // from class: sg.bigo.ads.core.mraid.g.1
        @Override // sg.bigo.ads.core.mraid.EnumC9319g
        /* renamed from: a */
        final boolean mo31478a(EnumC9326n enumC9326n) {
            return enumC9326n == EnumC9326n.INLINE;
        }
    },
    USE_CUSTOM_CLOSE("usecustomclose"),
    OPEN { // from class: sg.bigo.ads.core.mraid.g.2
        @Override // sg.bigo.ads.core.mraid.EnumC9319g
        /* renamed from: a */
        final boolean mo31478a(EnumC9326n enumC9326n) {
            return true;
        }
    },
    RESIZE { // from class: sg.bigo.ads.core.mraid.g.3
        @Override // sg.bigo.ads.core.mraid.EnumC9319g
        /* renamed from: a */
        final boolean mo31478a(EnumC9326n enumC9326n) {
            return true;
        }
    },
    SET_ORIENTATION_PROPERTIES(MRAIDPresenter.SET_ORIENTATION_PROPERTIES),
    PLAY_VIDEO { // from class: sg.bigo.ads.core.mraid.g.4
        @Override // sg.bigo.ads.core.mraid.EnumC9319g
        /* renamed from: a */
        final boolean mo31478a(EnumC9326n enumC9326n) {
            return enumC9326n == EnumC9326n.INLINE;
        }
    },
    STORE_PICTURE { // from class: sg.bigo.ads.core.mraid.g.5
        @Override // sg.bigo.ads.core.mraid.EnumC9319g
        /* renamed from: a */
        final boolean mo31478a(EnumC9326n enumC9326n) {
            return true;
        }
    },
    CREATE_CALENDAR_EVENT { // from class: sg.bigo.ads.core.mraid.g.6
        @Override // sg.bigo.ads.core.mraid.EnumC9319g
        /* renamed from: a */
        final boolean mo31478a(EnumC9326n enumC9326n) {
            return true;
        }
    },
    UNSPECIFIED("");


    /* renamed from: l */
    final String f27726l;

    EnumC9319g(String str) {
        this.f27726l = str;
    }

    /* synthetic */ EnumC9319g(String str, byte b2) {
        this(str);
    }

    /* renamed from: a */
    static EnumC9319g m31477a(String str) {
        for (EnumC9319g enumC9319g : values()) {
            if (enumC9319g.f27726l.equals(str)) {
                return enumC9319g;
            }
        }
        return UNSPECIFIED;
    }

    /* renamed from: a */
    boolean mo31478a(EnumC9326n enumC9326n) {
        return false;
    }
}
