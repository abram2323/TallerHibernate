package com.tienda;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        HibernateProductRepository productDAO = new HibernateProductRepository();

        try {
            System.out.println("SISTEMA DE GESTIÓN DE INVENTARIO\n");

            // 1. Mostrar productos
            System.out.println("1. Productos en inventario:");
            List<Product> products = productDAO.getAllProducts();
            for (Product p : products) {
                System.out.println("   - " + p);
            }

            // 2. Crear producto (con validación)
            System.out.println("\n2. Creando nuevo producto...");
            try {
                Product newProduct = new Product("Bicicleta vintage", 200.00, 2, "Deportes", "Bicicleta clásica en buen estado");
                Product createdProduct = productDAO.addProduct(newProduct);
                System.out.println("    Producto creado: " + createdProduct);
            } catch (IllegalArgumentException e) {
                System.out.println("    Error: " + e.getMessage());
            }

            // 3. Buscar por ID
            System.out.println("\n3. Buscando producto por ID...");
            int idBuscado = 1;
            Product foundProduct = productDAO.getProductById(idBuscado);
            if (foundProduct != null) {
                System.out.println("    Producto encontrado: " + foundProduct);
            } else {
                System.out.println("    No se encontró el producto con ID " + idBuscado);
            }

            // 4. Actualizar
            System.out.println("\n4. Actualizando producto...");
            if (foundProduct != null) {
                foundProduct.setPrice(180.00);
                foundProduct.setStock(1);
                boolean updated = productDAO.updateProduct(foundProduct);
                System.out.println(updated ? "    Producto actualizado." : "    No se pudo actualizar.");
            }

            // 5. Verificar cambios
            System.out.println("\n5. Verificando cambios...");
            if (foundProduct != null) {
                Product updatedProduct = productDAO.getProductById(foundProduct.getId());
                System.out.println("    Producto actualizado: " + updatedProduct);
            }

            // 6. Eliminar
            System.out.println("\n6. Eliminando producto...");
            int idAEliminar = 60;
            boolean deleted = productDAO.deleteProduct(idAEliminar);
            System.out.println(deleted
                    ? "    Producto eliminado." 
                    : "    No se encontró producto con ese ID.");

            // 7. Mostrar inventario final
            System.out.println("\n7. Inventario actualizado:");
            List<Product> updatedList = productDAO.getAllProducts();
            for (Product p : updatedList) {
                System.out.println("   - " + p);
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
