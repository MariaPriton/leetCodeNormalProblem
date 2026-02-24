import java.util.*;
import java.util.stream.Collectors;
class ProductDetail{
    public String name;
    public Integer quantity;
    public Double price;
    public String category;

    ProductDetail(String name,Integer quantity,Double price,String category){
        this.name=name;
        this.quantity=quantity;
        this.price=price;
        this.category=category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }


    public Double getActualPrice() {
        return this.price*this.quantity;
    }


}

class ObjectGroupSum {
    public static void main(String[] args) {
        List<ProductDetail> productDetails = new ArrayList<>();
        productDetails.add(new ProductDetail("Carrot",10,20.0,"Vegetable"));
        productDetails.add(new ProductDetail("Beet Root",20,40.0,"Vegetable"));
        productDetails.add(new ProductDetail("Mango",10,40.0,"Fruits"));
        productDetails.add(new ProductDetail("Orange",30,60.0,"Fruits"));
        productDetails.add(new ProductDetail("Sugar",10,20.0,"Grocery"));

        System.out.println(productDetails.stream().collect(Collectors.groupingBy(ProductDetail::getPrice,Collectors.summingInt(ProductDetail::getQuantity))));
        System.out.println(productDetails.stream().collect(Collectors.groupingBy(ProductDetail::getCategory,Collectors.summingDouble(i->i.getQuantity()*i.getPrice()))));
        productDetails.stream().sorted(Comparator.comparingInt(ProductDetail::getQuantity)).toList();



        Map<String,List<ProductDetail>> categoryMap =productDetails.stream().collect(Collectors.groupingBy(ProductDetail::getCategory));
        System.out.println(categoryMap);
        Map<String,Double> result = new HashMap<>();
        for(Map.Entry<String,List<ProductDetail>> i :categoryMap.entrySet()){
            result.put(i.getKey(),i.getValue().stream().mapToDouble(ProductDetail::getActualPrice).sum());
        }
        System.out.println(result);

        List<ProductDetail> productDetails1 = productDetails.stream().filter(productDetail -> productDetail.getCategory().equalsIgnoreCase("Fruits")).toList();
        System.out.println(productDetails1);

        // Group by category and sum actual prices in one step
        Map<String, Double> categoryTotals = productDetails.stream()
                .collect(Collectors.groupingBy(
                        ProductDetail::getCategory,
                        Collectors.summingDouble(ProductDetail::getActualPrice)
                ));

        Map<String, Long> categoryTotals1 = productDetails.stream()
                .collect(Collectors.groupingBy(
                        ProductDetail::getCategory,
                        Collectors.counting()
                ));
        Map<String, List<ProductDetail>> categoryTotals2 = productDetails.stream()
                .collect(Collectors.groupingBy(ProductDetail::getCategory));

        categoryTotals.forEach((c,t)->System.out.println(c));
        categoryTotals.forEach((category, total) ->
                System.out.println("Category: " + category + ", Total: " + total)
        );



    }




}