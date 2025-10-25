// Model
public class Course {
    public int id;
    public String title;
}

// Retrofit API
public interface CourseApi {
    @GET("/api/courses")
    Call<List<Course>> getCourses();
}

// Singleton Retrofit
public final class RetrofitInstance {
    private static volatile Retrofit retrofit;

    private RetrofitInstance() {}

    public static Retrofit get() {
        if (retrofit == null) {
            synchronized (RetrofitInstance.class) {
                if (retrofit == null) {
                    retrofit = new Retrofit.Builder()
                        .baseUrl("https://tu-backend.com")
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();
                }
            }
        }
        return retrofit;
    }

    public static CourseApi api() {
        return get().create(CourseApi.class);
    }
}

// Repository
public class CourseRepository {
    private final CourseApi api = RetrofitInstance.api();

    public void fetchCourses(Callback<List<Course>> callback) {
        api.getCourses().enqueue(callback);
    }
}

// ViewModel
public class CourseViewModel extends ViewModel {
    private final MutableLiveData<List<Course>> courses = new MutableLiveData<>();
    private final MutableLiveData<String> error = new MutableLiveData<>();
    private final CourseRepository repo = new CourseRepository();

    public LiveData<List<Course>> getCourses() { return courses; }
    public LiveData<String> getError() { return error; }

    public void load() {
        repo.fetchCourses(new Callback<List<Course>>() {
            @Override public void onResponse(Call<List<Course>> call, Response<List<Course>> r) {
                if (r.isSuccessful()) courses.postValue(r.body());
                else error.postValue("Error: " + r.code());
            }
            @Override public void onFailure(Call<List<Course>> call, Throwable t) {
                error.postValue(t.getMessage());
            }
        });
    }
}

// View (Activity)
public class MainActivity extends AppCompatActivity {
    private CourseViewModel vm;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        vm = new ViewModelProvider(this).get(CourseViewModel.class);

        vm.getCourses().observe(this, list -> {
            // Actualizas RecyclerView
        });
        vm.getError().observe(this, msg -> {
            // Muestras error
        });

        vm.load();
    }
}
