package com.clientui.controller;


import com.clientui.beans.ProductBean;
import com.clientui.proxies.MicroserviceProductsProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ClientController {

    private final MicroserviceProductsProxy productsProxy;

    public ClientController(MicroserviceProductsProxy microserviceProductsProxy) {
        this.productsProxy = microserviceProductsProxy;
    }

    @RequestMapping("/")
    public String home(Model model){
        List<ProductBean> produits = this.productsProxy.listeDesProduits();
        model.addAttribute("produits", produits);
        return "home";
    }

    @RequestMapping("details-produit/{id}")
    public String detailsProduit(@PathVariable int id, Model model){
        ProductBean produit = this.productsProxy.recupererUnProduit(id);
        model.addAttribute("produit", produit);
        return "details-produit";
    }
}
