const API_BASE = '';

async function apiPost(path, body){
    const response = await fetch(API_BASE + path, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
    });

    const data = await response.json();
    if(!response.ok){
        throw new Error(data.erro || data.message || 'Erro na requisição');
    }
    return data;
}

async function apiGet(path){
    const response = await response.json();
    if(!response.ok){
        throw new Error(data.erro || data.message || "Erro na requisição");
    }
    return data;
}

const api = {
    converter: (tipo, valor, transmissao) =>
        apiPost("/api/convert", {tipo, valor, transmissao}),
    calcularBicos: (payload) =>
        apiPost("/api/injectors/calculate", payload),
    calcularPorVeiculo: (payload) =>
        apiPost("/api/injectors/calculate-from-vehicle", payload),
    estimarPotencia: (payload) =>
        apiPost("/api/power/estimate", payload),
    buscarVeiculos: (marca, modelo, ano)=> {
        const params = new URLSearchParams();
        if(marca) params.append('marca', marca);
        if(modelo) params.append('modelo', modelo);
        if(ano) params.append('ano', ano);
        return apiGet('/api/vehicles?' + params.toString());
    }
};