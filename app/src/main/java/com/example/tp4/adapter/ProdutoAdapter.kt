import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tp4.R
import com.example.tp4.model.Produto

class ProdutoAdapter(private val listaProdutos: List<Produto>) :
    RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder>() {

    // 1. ViewHolder: Segura as referências das views de um item
    class ProdutoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProduto: ImageView = view.findViewById(R.id.imgProduto)
        val txtNome: TextView = view.findViewById(R.id.txtNomeProduto)
        val txtPreco: TextView = view.findViewById(R.id.txtPrecoProduto)
    }

    // 2. Infla o layout do item (XML -> View)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProdutoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produto, parent, false)
        return ProdutoViewHolder(view)
    }

    // 3. Vincula os dados do produto específico às views
    // No onBindViewHolder do seu Adapter:
    override fun onBindViewHolder(holder: ProdutoViewHolder, position: Int) {
        val produto = listaProdutos[position]

        holder.txtNome.text = produto.nome
        holder.txtPreco.text = String.format("R$ %.2f", produto.preco)

        // Carrega a imagem local usando o ID
        holder.imgProduto.setImageResource(produto.imagemResId)
    }

    override fun getItemCount(): Int = listaProdutos.size
}