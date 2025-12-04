import { useState } from "react";
import { api, type CreateReservationRequest, type UpdateReservationRequest } from "./api";
import "./index.css";

export default function App() {
    const [clientId, setClientId] = useState<number>(0);
    const [timeSlotId, setTimeSlotId] = useState<number>(0);
    const [createResult, setCreateResult] = useState<any>(null);

    const [reservationId, setReservationId] = useState<number>(0);
    const [status, setStatus] = useState<string>("CREATED");
    const [updateResult, setUpdateResult] = useState<any>(null);

    const [getId, setGetId] = useState<number>(0);
    const [getResult, setGetResult] = useState<any>(null);

    const [clientQueryId, setClientQueryId] = useState<number>(0);
    const [clientReservations, setClientReservations] = useState<any>(null);

    async function handleCreate() {
        const body: CreateReservationRequest = { clientId, timeSlotId };
        const res = await api.createReservation(body);
        setCreateResult(res);
    }

    async function handleUpdate() {
        const body: UpdateReservationRequest = { status };
        const res = await api.updateReservation(reservationId, body);
        setUpdateResult(res);
    }

    async function handleGet() {
        const res = await api.getReservation(getId);
        setGetResult(res);
    }

    async function handleGetClientReservations() {
        const res = await api.getReservationsForClient(clientQueryId);
        setClientReservations(res);
    }

    return (
        <div style={{ padding: 30 }}>
            <h1>Reservation Service Test UI</h1>

            <div className="card">
                <h2>Create Reservation</h2>

                <input
                    type="number"
                    placeholder="clientId"
                    value={clientId}
                    onChange={(e) => setClientId(Number(e.target.value))}
                /><br/>

                <input
                    type="number"
                    placeholder="timeSlotId"
                    value={timeSlotId}
                    onChange={(e) => setTimeSlotId(Number(e.target.value))}
                /><br/>

                <button onClick={handleCreate}>Create</button>

                <pre>{JSON.stringify(createResult, null, 2)}</pre>
            </div>

            <hr/>

            <div className="card">
                <h2>Update Reservation</h2>

                <input
                    type="number"
                    placeholder="reservationId"
                    value={reservationId}
                    onChange={(e) => setReservationId(Number(e.target.value))}
                /><br/>

                <input
                    type="text"
                    placeholder="status (CREATED/CANCELED)"
                    value={status}
                    onChange={(e) => setStatus(e.target.value)}
                /><br/>

                <button onClick={handleUpdate}>Update</button>

                <pre>{JSON.stringify(updateResult, null, 2)}</pre>
            </div>

            <hr/>

            <div className="card">
                <h2>Get Reservation By ID</h2>

                <input
                    type="number"
                    placeholder="id"
                    value={getId}
                    onChange={(e) => setGetId(Number(e.target.value))}
                /><br/>

                <button onClick={handleGet}>Get</button>

                <pre>{JSON.stringify(getResult, null, 2)}</pre>
            </div>

            <hr/>

            <div className="card">
                <h2>Get Reservations for Client</h2>

                <input
                    type="number"
                    placeholder="clientId"
                    value={clientQueryId}
                    onChange={(e) => setClientQueryId(Number(e.target.value))}
                /><br/>

                <button onClick={handleGetClientReservations}>Get All</button>

                <pre>{JSON.stringify(clientReservations, null, 2)}</pre>
            </div>
        </div>
    );
}