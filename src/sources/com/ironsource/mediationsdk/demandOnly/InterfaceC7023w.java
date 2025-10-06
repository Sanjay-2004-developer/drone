package com.ironsource.mediationsdk.demandOnly;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0005\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\n¨\u0006\f"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/w;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "(Ljava/lang/Object;)V", "", "instanceId", "(Ljava/lang/String;Ljava/lang/Object;)V", "(Ljava/lang/String;)Ljava/lang/Object;", "b", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.demandOnly.w */
/* loaded from: classes3.dex */
public interface InterfaceC7023w<T> {

    @Metadata(m29323d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\n\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\tR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/w$a;", "Lcom/ironsource/mediationsdk/demandOnly/w;", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyInterstitialListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "", "instanceId", "b", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyInterstitialListener;", "defaultListener", "", "Lcom/ironsource/mediationsdk/demandOnly/v;", "Ljava/util/Map;", "listenerWrappers", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.w$a */
    public static final class a implements InterfaceC7023w<ISDemandOnlyInterstitialListener> {

        /* renamed from: a, reason: from kotlin metadata */
        private ISDemandOnlyInterstitialListener defaultListener = new C7022v();

        /* renamed from: b, reason: from kotlin metadata */
        private final Map<String, C7022v> listenerWrappers = new HashMap();

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7023w
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo21383a(ISDemandOnlyInterstitialListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.defaultListener = new C7022v(listener);
            for (String str : this.listenerWrappers.keySet()) {
                Map<String, C7022v> map = this.listenerWrappers;
                ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener = this.defaultListener;
                Intrinsics.checkNotNull(iSDemandOnlyInterstitialListener, "null cannot be cast to non-null type com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListenerWrapper");
                map.put(str, (C7022v) iSDemandOnlyInterstitialListener);
            }
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7023w
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo21384a(String instanceId, ISDemandOnlyInterstitialListener listener) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listenerWrappers.put(instanceId, new C7022v(listener));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7023w
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ISDemandOnlyInterstitialListener mo21382a(String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            C7022v c7022v = this.listenerWrappers.get(instanceId);
            return c7022v != null ? c7022v : this.defaultListener;
        }
    }

    @Metadata(m29323d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\n\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\tR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u0011"}, m29324d2 = {"Lcom/ironsource/mediationsdk/demandOnly/w$b;", "Lcom/ironsource/mediationsdk/demandOnly/w;", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyRewardedVideoListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "a", "", "instanceId", "b", "Lcom/ironsource/mediationsdk/demandOnly/ISDemandOnlyRewardedVideoListener;", "defaultListener", "", "Lcom/ironsource/mediationsdk/demandOnly/x;", "Ljava/util/Map;", "listenerWrappers", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.demandOnly.w$b */
    public static final class b implements InterfaceC7023w<ISDemandOnlyRewardedVideoListener> {

        /* renamed from: a, reason: from kotlin metadata */
        private ISDemandOnlyRewardedVideoListener defaultListener = new C7024x();

        /* renamed from: b, reason: from kotlin metadata */
        private final Map<String, C7024x> listenerWrappers = new HashMap();

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7023w
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo21383a(ISDemandOnlyRewardedVideoListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.defaultListener = new C7024x(listener);
            for (String str : this.listenerWrappers.keySet()) {
                Map<String, C7024x> map = this.listenerWrappers;
                ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = this.defaultListener;
                Intrinsics.checkNotNull(iSDemandOnlyRewardedVideoListener, "null cannot be cast to non-null type com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListenerWrapper");
                map.put(str, (C7024x) iSDemandOnlyRewardedVideoListener);
            }
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7023w
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo21384a(String instanceId, ISDemandOnlyRewardedVideoListener listener) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listenerWrappers.put(instanceId, new C7024x(listener));
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC7023w
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ISDemandOnlyRewardedVideoListener mo21382a(String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            C7024x c7024x = this.listenerWrappers.get(instanceId);
            return c7024x != null ? c7024x : this.defaultListener;
        }
    }

    /* renamed from: a */
    T mo21382a(String instanceId);

    /* renamed from: a */
    void mo21383a(T listener);

    /* renamed from: a */
    void mo21384a(String instanceId, T listener);
}
