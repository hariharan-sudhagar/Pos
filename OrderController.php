<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use Illuminate\Http\Request;
use App\Models\Product;
use App\Models\Order;
use App\Models\User;
use Illuminate\Support\Facades\DB;

class OrderController extends Controller
{
public function store(Request $req) {
    $validated = $req->validate([
        'customer_name' => 'nullable|string|max:255',
        'payment_method' => 'required|string|in:Cash,Card,UPI',
        'items' => 'required|array|min:1',
        'items.*.product_id' => 'required|exists:products,id',
        'items.*.qty' => 'required|integer|min:1',
    ]);

    return DB::transaction(function() use ($validated) {
        $total = 0;
        $itemPayloads = [];

        foreach ($validated['items'] as $row) {
            $product = Product::findOrFail($row['product_id']);
            $lineTotal = $product->price * $row['qty'];
            $total += $lineTotal;

            $itemPayloads[] = [
                'product_id' => $product->id,
                'qty' => $row['qty'],
                'price' => $product->price,
                'line_total' => $lineTotal
            ];
        }

        $order = Order::create([
            'customer_name' => $validated['customer_name'] ?? null,
            'payment_method' => $validated['payment_method'],
            'total' => $total,
        ]);

        foreach ($itemPayloads as $it) {
            $order->items()->create($it);
        }

        return response()->json([
            'message' => 'Order created',
            'order_id' => $order->id,
            'total' => (float) $order->total
        ], 201);
    });
}


}
