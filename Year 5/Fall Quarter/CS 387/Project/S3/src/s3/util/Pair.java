package s3.util;


import java.util.Objects;


public class Pair<T1,T2> {
	public T1 m_a;
	public T2 m_b;
	
	public Pair(T1 a,T2 b) {
		m_a = a;
		m_b = b;
	}

	@Override
	public boolean equals(Object obj) {
    	if (!(obj instanceof Pair)) {
        	return false;
    	}
    	Pair<?, ?> other = (Pair<?, ?>) obj;
    	return Objects.equals(m_a, other.m_a) && Objects.equals(m_b, other.m_b);
	}

	@Override
	public int hashCode() {
		return Objects.hash(m_a, m_b);
	}
}
