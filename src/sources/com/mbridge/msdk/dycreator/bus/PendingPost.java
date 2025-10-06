package com.mbridge.msdk.dycreator.bus;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
final class PendingPost {

    /* renamed from: d */
    private static final List<PendingPost> f19756d = new ArrayList();

    /* renamed from: a */
    Object f19757a;

    /* renamed from: b */
    Subscription f19758b;

    /* renamed from: c */
    PendingPost f19759c;

    private PendingPost(Object obj, Subscription subscription) {
        this.f19757a = obj;
        this.f19758b = subscription;
    }

    /* renamed from: a */
    static PendingPost m24742a(Subscription subscription, Object obj) {
        List<PendingPost> list = f19756d;
        synchronized (list) {
            int size = list.size();
            if (size > 0) {
                PendingPost remove = list.remove(size - 1);
                remove.f19757a = obj;
                remove.f19758b = subscription;
                remove.f19759c = null;
                return remove;
            }
            return new PendingPost(obj, subscription);
        }
    }

    /* renamed from: a */
    static void m24743a(PendingPost pendingPost) {
        pendingPost.f19757a = null;
        pendingPost.f19758b = null;
        pendingPost.f19759c = null;
        List<PendingPost> list = f19756d;
        synchronized (list) {
            if (list.size() < 10000) {
                list.add(pendingPost);
            }
        }
    }
}
