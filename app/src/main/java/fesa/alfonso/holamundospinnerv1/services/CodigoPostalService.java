package fesa.alfonso.holamundospinnerv1.services;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import fesa.alfonso.holamundospinnerv1.models.DireccionModel;
import fesa.alfonso.holamundospinnerv1.models.EstadoModel;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.GET;

public class CodigoPostalService {

    private static final String BASE_URL = "https://utilidades.vmartinez84.xyz/";

    private ApiService apiService;

    public CodigoPostalService(){

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);
    }

    public void obtenerTodosLosEstados(ApiCallback<List<EstadoModel>> callback){

        Call<List<EstadoModel>> call = apiService.obtenerEstados();

        call.enqueue(new Callback<List<EstadoModel>>() {
            @Override
            public void onResponse(Call<List<EstadoModel>> call, Response<List<EstadoModel>> response) {

                if(response.isSuccessful() && response.body()!=null){
                    callback.onSuccess(response.body());
                }else{
                    callback.onError("Error: "+response.code());
                }

            }

            @Override
            public void onFailure(Call<List<EstadoModel>> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void guardarDireccion(DireccionModel direccion, ApiCallback<String> callback){

        Log.d("DireccionJSON", direccion.toString());

        if(callback != null){
            callback.onSuccess("Dirección guardada correctamente");
        }
    }

    private interface ApiService{

        @GET("api/CodigosPostales/Estados")
        Call<List<EstadoModel>> obtenerEstados();

    }
}