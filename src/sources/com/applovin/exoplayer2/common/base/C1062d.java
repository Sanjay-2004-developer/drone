package com.applovin.exoplayer2.common.base;

import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: com.applovin.exoplayer2.common.base.d */
/* loaded from: classes.dex */
final class C1062d<T> extends Optional<T> {
    private final T reference;

    @Override // com.applovin.exoplayer2.common.base.Optional
    public boolean isPresent() {
        return true;
    }

    C1062d(T t) {
        this.reference = t;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public T get() {
        return this.reference;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    /* renamed from: or */
    public T mo3611or(T t) {
        Preconditions.checkNotNull(t, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    /* renamed from: or */
    public Optional<T> mo3609or(Optional<? extends T> optional) {
        Preconditions.checkNotNull(optional);
        return this;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    /* renamed from: or */
    public T mo3610or(Supplier<? extends T> supplier) {
        Preconditions.checkNotNull(supplier);
        return this.reference;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public T orNull() {
        return this.reference;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public Set<T> asSet() {
        return Collections.singleton(this.reference);
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public <V> Optional<V> transform(Function<? super T, V> function) {
        return new C1062d(Preconditions.checkNotNull(function.apply(this.reference), "the Function passed to Optional.transform() must not return null."));
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public boolean equals(@NullableDecl Object obj) {
        if (obj instanceof C1062d) {
            return this.reference.equals(((C1062d) obj).reference);
        }
        return false;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // com.applovin.exoplayer2.common.base.Optional
    public String toString() {
        return "Optional.of(" + this.reference + ")";
    }
}
