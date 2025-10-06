package com.mbridge.msdk.dycreator.bus;

/* loaded from: classes3.dex */
final class Subscription {

    /* renamed from: a */
    final Object f19768a;

    /* renamed from: b */
    final SubscriberMethod f19769b;

    Subscription(Object obj, SubscriberMethod subscriberMethod) {
        this.f19768a = obj;
        this.f19769b = subscriberMethod;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) obj;
        return this.f19768a == subscription.f19768a && this.f19769b.equals(subscription.f19769b);
    }

    public final int hashCode() {
        return this.f19768a.hashCode() + this.f19769b.f19765d.hashCode();
    }
}
