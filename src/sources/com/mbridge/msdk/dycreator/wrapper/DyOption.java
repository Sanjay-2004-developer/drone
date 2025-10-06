package com.mbridge.msdk.dycreator.wrapper;

import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.List;

/* loaded from: classes3.dex */
public class DyOption {

    /* renamed from: a */
    private List<String> f19807a;

    /* renamed from: b */
    private File f19808b;

    /* renamed from: c */
    private CampaignEx f19809c;

    /* renamed from: d */
    private DyAdType f19810d;

    /* renamed from: e */
    private String f19811e;

    /* renamed from: f */
    private boolean f19812f;

    /* renamed from: g */
    private boolean f19813g;

    /* renamed from: h */
    private boolean f19814h;

    /* renamed from: i */
    private boolean f19815i;

    /* renamed from: j */
    private boolean f19816j;

    /* renamed from: k */
    private boolean f19817k;

    /* renamed from: l */
    private int f19818l;

    /* renamed from: m */
    private int f19819m;

    /* renamed from: n */
    private int f19820n;

    /* renamed from: o */
    private int f19821o;

    /* renamed from: p */
    private int f19822p;

    /* renamed from: q */
    private int f19823q;

    /* renamed from: r */
    private DyCountDownListenerWrapper f19824r;

    public interface IViewOptionBuilder {
        IViewOptionBuilder adChoiceLink(String str);

        DyOption build();

        IViewOptionBuilder campaignEx(CampaignEx campaignEx);

        IViewOptionBuilder canSkip(boolean z);

        IViewOptionBuilder countDownTime(int i2);

        IViewOptionBuilder dyAdType(DyAdType dyAdType);

        IViewOptionBuilder file(File file);

        IViewOptionBuilder fileDirs(List<String> list);

        IViewOptionBuilder isApkInfoVisible(boolean z);

        IViewOptionBuilder isClickButtonVisible(boolean z);

        IViewOptionBuilder isLogoVisible(boolean z);

        IViewOptionBuilder isScreenClick(boolean z);

        IViewOptionBuilder isShakeVisible(boolean z);

        IViewOptionBuilder orientation(int i2);

        IViewOptionBuilder shakeStrenght(int i2);

        IViewOptionBuilder shakeTime(int i2);

        IViewOptionBuilder templateType(int i2);
    }

    public List<String> getFileDirs() {
        return this.f19807a;
    }

    public File getFile() {
        return this.f19808b;
    }

    public CampaignEx getCampaignEx() {
        return this.f19809c;
    }

    public DyAdType getDyAdType() {
        return this.f19810d;
    }

    public boolean isCanSkip() {
        return this.f19813g;
    }

    public String getAdChoiceLink() {
        return this.f19811e;
    }

    public boolean isClickScreen() {
        return this.f19812f;
    }

    public boolean isClickButtonVisible() {
        return this.f19814h;
    }

    public boolean isApkInfoVisible() {
        return this.f19816j;
    }

    public boolean isShakeVisible() {
        return this.f19815i;
    }

    public boolean isLogoVisible() {
        return this.f19817k;
    }

    public int getShakeStrenght() {
        return this.f19818l;
    }

    public int getShakeTime() {
        return this.f19819m;
    }

    public int getOrientation() {
        return this.f19820n;
    }

    public int getCountDownTime() {
        return this.f19821o;
    }

    public int getCurrentCountDown() {
        return this.f19822p;
    }

    public int getTemplateType() {
        return this.f19823q;
    }

    public void setDyCountDownListener(int i2) {
        DyCountDownListenerWrapper dyCountDownListenerWrapper = this.f19824r;
        if (dyCountDownListenerWrapper != null) {
            dyCountDownListenerWrapper.getCountDownValue(i2);
        }
        this.f19822p = i2;
    }

    public void setDyCountDownListenerWrapper(DyCountDownListenerWrapper dyCountDownListenerWrapper) {
        this.f19824r = dyCountDownListenerWrapper;
    }

    public DyOption(Builder builder) {
        this.f19807a = builder.f19825a;
        this.f19808b = builder.f19826b;
        this.f19809c = builder.f19827c;
        this.f19810d = builder.f19828d;
        this.f19813g = builder.f19829e;
        this.f19811e = builder.f19830f;
        this.f19812f = builder.f19831g;
        this.f19814h = builder.f19832h;
        this.f19816j = builder.f19834j;
        this.f19815i = builder.f19833i;
        this.f19817k = builder.f19835k;
        this.f19818l = builder.f19836l;
        this.f19819m = builder.f19837m;
        this.f19820n = builder.f19838n;
        this.f19821o = builder.f19839o;
        this.f19823q = builder.f19840p;
    }

    public static class Builder implements IViewOptionBuilder {

        /* renamed from: a */
        private List<String> f19825a;

        /* renamed from: b */
        private File f19826b;

        /* renamed from: c */
        private CampaignEx f19827c;

        /* renamed from: d */
        private DyAdType f19828d;

        /* renamed from: e */
        private boolean f19829e;

        /* renamed from: f */
        private String f19830f;

        /* renamed from: g */
        private boolean f19831g;

        /* renamed from: h */
        private boolean f19832h;

        /* renamed from: i */
        private boolean f19833i;

        /* renamed from: j */
        private boolean f19834j;

        /* renamed from: k */
        private boolean f19835k;

        /* renamed from: l */
        private int f19836l;

        /* renamed from: m */
        private int f19837m;

        /* renamed from: n */
        private int f19838n;

        /* renamed from: o */
        private int f19839o;

        /* renamed from: p */
        private int f19840p;

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder fileDirs(List<String> list) {
            this.f19825a = list;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder file(File file) {
            this.f19826b = file;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder campaignEx(CampaignEx campaignEx) {
            this.f19827c = campaignEx;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder dyAdType(DyAdType dyAdType) {
            this.f19828d = dyAdType;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder canSkip(boolean z) {
            this.f19829e = z;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isScreenClick(boolean z) {
            this.f19831g = z;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder adChoiceLink(String str) {
            this.f19830f = str;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isClickButtonVisible(boolean z) {
            this.f19832h = z;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isApkInfoVisible(boolean z) {
            this.f19834j = z;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isShakeVisible(boolean z) {
            this.f19833i = z;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isLogoVisible(boolean z) {
            this.f19835k = z;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder shakeStrenght(int i2) {
            this.f19836l = i2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder shakeTime(int i2) {
            this.f19837m = i2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder orientation(int i2) {
            this.f19838n = i2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder countDownTime(int i2) {
            this.f19839o = i2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder templateType(int i2) {
            this.f19840p = i2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public DyOption build() {
            return new DyOption(this);
        }
    }
}
