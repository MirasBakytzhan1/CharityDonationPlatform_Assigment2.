package com.charity;

public abstract class BaseEntity {
    private int id;

    public BaseEntity(int id) { this.id = id; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    @Override
    public abstract String toString();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BaseEntity other = (BaseEntity) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return 31 * getClass().hashCode() + Integer.hashCode(id);
    }
}
