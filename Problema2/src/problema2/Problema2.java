public interface ProductApi {
    @GET("/api/products") Call<List<Product>> getProducts();
    @POST("/api/products") Call<Product> create(@Body Product p);
    @PUT("/api/products/{id}") Call<Product> update(@Path("id") int id, @Body Product p);
    @DELETE("/api/products/{id}") Call<Void> delete(@Path("id") int id);
}

public class ProductApiFacade {
    private final ProductApi api = RetrofitInstance.get().create(ProductApi.class);

    public void list(Callback<List<Product>> cb) { api.getProducts().enqueue(cb); }
    public void create(Product p, Callback<Product> cb) { api.create(p).enqueue(cb); }
    public void update(int id, Product p, Callback<Product> cb) { api.update(id, p).enqueue(cb); }
    public void delete(int id, Callback<Void> cb) { api.delete(id).enqueue(cb); }
}

// Repository ahora depende de la fachada (no de Retrofit):
public class ProductRepository {
    private final ProductApiFacade facade = new ProductApiFacade();
    public void getAll(Callback<List<Product>> cb) { facade.list(cb); }
    // etc.
}
