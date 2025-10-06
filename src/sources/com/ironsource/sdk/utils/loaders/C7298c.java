package com.ironsource.sdk.utils.loaders;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p433io.CloseableKt;

@Metadata(m29323d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\b\u0010\tJ&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\tJ&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0011"}, m29324d2 = {"Lcom/ironsource/sdk/utils/loaders/c;", "Lcom/ironsource/sdk/utils/loaders/d;", "", "url", "", "d", "Lkotlin/Result;", "Landroid/graphics/drawable/Drawable;", "b", "(Ljava/lang/String;)Ljava/lang/Object;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "a", "Lcom/ironsource/sdk/utils/loaders/a;", "Lcom/ironsource/sdk/utils/loaders/a;", "connectionFactory", "<init>", "(Lcom/ironsource/sdk/utils/loaders/a;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.utils.loaders.c */
/* loaded from: classes3.dex */
public final class C7298c implements InterfaceC7299d {

    /* renamed from: a, reason: from kotlin metadata */
    private final InterfaceC7296a connectionFactory;

    /* JADX WARN: Multi-variable type inference failed */
    public C7298c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C7298c(InterfaceC7296a connectionFactory) {
        Intrinsics.checkNotNullParameter(connectionFactory, "connectionFactory");
        this.connectionFactory = connectionFactory;
    }

    public /* synthetic */ C7298c(InterfaceC7296a interfaceC7296a, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? C7297b.f18605a : interfaceC7296a);
    }

    /* renamed from: b */
    private final Object m23873b(String url) {
        Object createFromPath;
        Exception exc;
        File file = new File(url);
        if (file.exists()) {
            createFromPath = Drawable.createFromPath(file.getPath());
            if (createFromPath != null) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m32203constructorimpl(createFromPath);
            }
            Result.Companion companion2 = Result.INSTANCE;
            exc = new Exception("failed to create a drawable");
        } else {
            Result.Companion companion3 = Result.INSTANCE;
            exc = new Exception("file does not exists");
        }
        createFromPath = ResultKt.createFailure(exc);
        return Result.m32203constructorimpl(createFromPath);
    }

    /* renamed from: c */
    private final Object m23874c(String url) {
        InputStream mo23872a = this.connectionFactory.mo23872a(url);
        try {
            Object createFromStream = Drawable.createFromStream(mo23872a, new File(url).getName());
            CloseableKt.closeFinally(mo23872a, null);
            if (createFromStream == null) {
                Result.Companion companion = Result.INSTANCE;
                createFromStream = ResultKt.createFailure(new Exception("failed to create a drawable"));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
            }
            return Result.m32203constructorimpl(createFromStream);
        } finally {
        }
    }

    /* renamed from: d */
    private final boolean m23875d(String url) {
        return URLUtil.isHttpsUrl(url);
    }

    @Override // com.ironsource.sdk.utils.loaders.InterfaceC7299d
    /* renamed from: a */
    public Object mo23876a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            return m23875d(url) ? m23874c(url) : m23873b(url);
        } catch (Exception e2) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m32203constructorimpl(ResultKt.createFailure(e2));
        }
    }
}
