package com.google.common.graph;

@ElementTypesAreNonnullByDefault
/* loaded from: classes3.dex */
public interface MutableNetwork<N, E> extends Network<N, E> {
    boolean addEdge(EndpointPair<N> endpointPair, E e2);

    boolean addEdge(N n2, N n3, E e2);

    boolean addNode(N n2);

    boolean removeEdge(E e2);

    boolean removeNode(N n2);
}
