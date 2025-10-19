package web.artdivision.mapper;

public interface Mappable<D, M> {
    D toDto(M model);
    M toModel(D dto);
}
