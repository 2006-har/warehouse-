const API="http://localhost:8080/api/inventory"

async function addInventory(){

let data={
productName:document.getElementById("productName").value,
warehouseLocation:document.getElementById("location").value,
quantity:document.getElementById("quantity").value,
supplierName:document.getElementById("supplier").value
}

await fetch(API,{
method:"POST",
headers:{'Content-Type':'application/json'},
body:JSON.stringify(data)
})

loadInventory()
}

async function loadInventory(){

let res=await fetch(API)
let data=await res.json()

let table=""
data.forEach(i=>{

let statusClass="inStock"

if(i.stockStatus==="Low Stock")
statusClass="lowStock"

if(i.stockStatus==="Out of Stock")
statusClass="outStock"

table+=`
<tr>

<td>${i.inventoryId}</td>
<td>${i.productName}</td>
<td>${i.warehouseLocation}</td>
<td>${i.quantity}</td>

<td>
<span class="status ${statusClass}">
${i.stockStatus}
</span>
</td>

<td>
<button class="deleteBtn"
onclick="deleteInventory(${i.inventoryId})">
Delete
</button>
</td>

</tr>
`
})



document.getElementById("tableBody").innerHTML=table
}

async function deleteInventory(id){

await fetch(API+"/"+id,{method:"DELETE"})

loadInventory()
}

async function searchProduct(){

let name=document.getElementById("search").value

let res=await fetch(API+"/search/"+name)

let data=await res.json()

console.log(data)
}

loadInventory()