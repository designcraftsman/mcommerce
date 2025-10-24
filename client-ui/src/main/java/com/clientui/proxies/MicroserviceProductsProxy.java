package com.clientui.proxies;

import com.clientui.beans.ProductBean;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@FeignClient(name="api-gateway-server" ,url="http://localhost:9004/")
public interface MicroserviceProductsProxy {

    @GetMapping("/Produits")
    List<ProductBean> listeDesProduits();

    @GetMapping(value="/Produits/{id}")
    ProductBean recupererUnProduit(@PathVariable("id") int id);
}
