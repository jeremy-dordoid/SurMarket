package bo.edu.uajms.sistemasbermejo.programacionmovil.jeremiasperez.surmarket

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import bo.edu.uajms.sistemasbermejo.programacionmovil.jeremiasperez.surmarket.models.cartItem
import bo.edu.uajms.sistemasbermejo.programacionmovil.jeremiasperez.surmarket.models.product
import java.util.Locale

class FragmentCart : Fragment() {
    private lateinit var RCV_FRGCart_CartList: RecyclerView
    private lateinit var TXV_FRGCart_Subtotal: TextView
    private lateinit var TXV_FRGCart_Shipping: TextView
    private lateinit var TXV_FRGCart_Total: TextView
    private lateinit var BTN_FRGCart_Finish: Button

    private lateinit var adapterCart: AdapterCart
    private val listaCarrito = mutableListOf<cartItem>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        configureListeners()
        configureRecyclerView()
        loadSampleCart()
    }

    private fun initializeViews(view: View) {
        RCV_FRGCart_CartList = view.findViewById(R.id.RCV_FRGCart_CartList)
        TXV_FRGCart_Subtotal = view.findViewById(R.id.TXV_FRGCart_Subtotal)
        TXV_FRGCart_Shipping = view.findViewById(R.id.TXV_FRGCart_Shipping)
        TXV_FRGCart_Total = view.findViewById(R.id.TXV_FRGCart_Total)
        BTN_FRGCart_Finish = view.findViewById(R.id.BTN_FRGCart_Finish)
    }

    private fun configureListeners() {
        BTN_FRGCart_Finish.setOnClickListener {
            Toast.makeText(requireContext(), getString(R.string.FRGCart_ThanksMessage), Toast.LENGTH_SHORT).show()
        }
    }

    private fun configureRecyclerView() {
        adapterCart = AdapterCart(
            cartList = listaCarrito,
            clickOnPlus = {
                Toast.makeText(requireContext(), getString(R.string.ITCart_PlusMessage), Toast.LENGTH_SHORT).show()
            },
            clickOnMinus = {
                Toast.makeText(requireContext(), getString(R.string.ITCart_MinusMessage), Toast.LENGTH_SHORT).show()
            }
        )
        RCV_FRGCart_CartList.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = adapterCart
        }
    }

    private fun loadSampleCart() {
        val cartSample = listOf(
            cartItem(
                product = product(
                    id = 1,
                    name = "Té Verde Mate",
                    category = "Alimentos",
                    price = 4.99,
                    imageUrl = "",
                    description = "Té verde mate en bolsitas",
                    available = true,
                    stock = 10
                ),
                quantity = 1
            ),
            cartItem(
                product = product(
                    id = 2,
                    name = "Fideo",
                    category = "Alimentos",
                    price = 2.50,
                    imageUrl = "",
                    description = "Fideo tallarín",
                    available = true,
                    stock = 10
                ),
                quantity = 2
            ),
            cartItem(
                product = product(
                    id = 3,
                    name = "Dulce de Leche",
                    category = "Alimentos",
                    price = 3.75,
                    imageUrl = "",
                    description = "Dulce de leche en frasco",
                    available = true,
                    stock = 10
                ),
                quantity = 1
            ),
            cartItem(
                product = product(
                    id = 4,
                    name = "Arroz",
                    category = "Alimentos",
                    price = 4.50,
                    imageUrl = "",
                    description = "Arroz grano de oro 1 kg",
                    available = true,
                    stock = 10
                ),
                quantity = 3
            ),
            cartItem(
                product = product(
                    id = 5,
                    name = "Aceite",
                    category = "Alimentos",
                    price = 12.00,
                    imageUrl = "",
                    description = "Aceite de girasol 900 ml",
                    available = true,
                    stock = 10
                ),
                quantity = 1
            ),
            cartItem(
                product = product(
                    id = 6,
                    name = "Leche",
                    category = "Alimentos",
                    price = 6.50,
                    imageUrl = "",
                    description = "Leche entera 1 litro",
                    available = true,
                    stock = 10
                ),
                quantity = 2
            ),
            cartItem(
                product = product(
                    id = 7,
                    name = "Azúcar",
                    category = "Alimentos",
                    price = 5.25,
                    imageUrl = "",
                    description = "Azúcar blanca 1 kg",
                    available = true,
                    stock = 10
                ),
                quantity = 1
            ),
            cartItem(
                product = product(
                    id = 8,
                    name = "Café",
                    category = "Alimentos",
                    price = 18.90,
                    imageUrl = "",
                    description = "Café molido 250 g",
                    available = true,
                    stock = 10
                ),
                quantity = 1
            ),
            cartItem(
                product = product(
                    id = 8,
                    name = "soyjere",
                    category = "Alimentos",
                    price = 18.90,
                    imageUrl = "",
                    description = "jere molido 250 g",
                    available = true,
                    stock = 10
                ),
                quantity = 1
            ),
        )
        listaCarrito.clear()
        listaCarrito.addAll(cartSample)
        adapterCart.notifyChanged()
        updateSummary()
    }

    private fun updateSummary() {
        val subtotal = listaCarrito.sumOf { it.product.price * it.quantity }
        val shipping = 0.0
        TXV_FRGCart_Subtotal.text = formatCurrency(subtotal)
        TXV_FRGCart_Shipping.text = formatCurrency(shipping)
        TXV_FRGCart_Total.text = formatCurrency(subtotal + shipping)
    }

    private fun formatCurrency(value: Double): String {
        return String.format(Locale.US, getString(R.string.currency_format), value)
    }
}
